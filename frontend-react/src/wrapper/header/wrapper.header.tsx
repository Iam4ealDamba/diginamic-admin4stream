"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { FaBars, FaUserCircle } from "react-icons/fa";
import { getCookie, deleteCookie, hasCookie } from "cookies-next";
import { useAppSelector, useAppDispatch } from "@/store/store";
import axios from "axios";
import { executeToast } from "@/components/toast/toast.component";
import {
  setCurrentUserReducer,
  setLogoutReducer,
} from "@/store/currentSlice/current.slice";
import { MemberOneModel } from "@/models/entities/member/member.model";
import Link from "next/link";
import { customAxiosClient } from "@/services/axios.service";

// ||||||||||||||||||||||||||||| WrapperHeader Component ||||||||||||||||||||||||||||||||||||

interface IWrapperHeaderProps {}

const WrapperHeader: FC<IWrapperHeaderProps> = ({}) => {
  // Hooks
  const [isLoading, setIsLoading] = useState(true);
  const [currentUser, setCurrentUser] = useState<MemberOneModel>(
    {} as MemberOneModel
  );

  // Reducer
  const dispatch = useAppDispatch();
  const userSlice = useAppSelector((state) => state.current);

  // Functions
  const toggleSidebar = () => {
    const sidebar = document.getElementById("sidebar") as HTMLDivElement;
    const content = document.getElementById(
      "sidebar-content"
    ) as HTMLDivElement;
    let size = 15;
    let opacity = 1;

    sidebar?.classList.toggle("reduce");
    if (sidebar?.classList.contains("reduce")) {
      size = 0;
      opacity = 0;
    } else {
      size = 15;
      opacity = 1;
    }
    sidebar.style.width = `${size}rem`;
    content.style.opacity = opacity.toString();
  };

  const fetchCurrentUser = async () => {
    let response = await customAxiosClient
      .get("/api/auth/current", {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);

    console.log(response);

    if (response.code !== 200) {
      executeToast("Une erreur est survenue !", response.message);
    } else {
      dispatch(setCurrentUserReducer(response.data.user));
      setCurrentUser(response.data.user);
      setIsLoading(false);
    }
  };

  const handleLogout = () => () => {
    if (hasCookie("JTS")) {
      // delete token from cookie
      deleteCookie("JTS");

      // dispatch logout
      dispatch(setLogoutReducer());

      // reset current user
      setCurrentUser({} as MemberOneModel);

      // send to signin page
      location.href = "/signin";
    }
  };

  // Effect
  useEffect(() => {
    fetchCurrentUser();
  }, []);

  // Return
  return (
    <header className="w-full flex justify-between items-center px-10 py-4 shadow-sm bg-tw-primary transition-all duration-300">
      <button
        className="btn px-2 bg-tw-secondary cursor-pointer"
        onClick={toggleSidebar}
      >
        <FaBars className="text-3xl text-white" />
      </button>
      <div aria-label="breadcrumbs" className="flex-1"></div>
      <div aria-label="actions">
        <div className="dropdown dropdown-end text-tw-text-light">
          {isLoading ? (
            <div
              tabIndex={0}
              role="button"
              className="btn btn-secondary rounded-field"
            >
              <div className="flex items-center gap-x-2">
                <FaUserCircle aria-label="avatar" className="text-2xl" />
                <p>Loading </p>
                <p className="btn btn-circle loading w-6"></p>
              </div>
            </div>
          ) : (
            <>
              <div
                tabIndex={0}
                role="button"
                className="btn btn-secondary rounded-field"
              >
                <div className="flex items-center gap-x-2">
                  <FaUserCircle aria-label="avatar" className="text-2xl" />
                  <p>{currentUser.username}</p>
                </div>
              </div>
              <ul
                tabIndex={0}
                role="menu"
                className="menu dropdown-content bg-base-200 rounded-box z-1 mt-4 w-52 p-2 shadow-sm"
              >
                <li>
                  <Link href={`/members/me`}>Mon profil</Link>
                </li>
                <li>
                  <button onClick={handleLogout()}>Deconnexion</button>
                </li>
              </ul>
            </>
          )}
        </div>
      </div>
    </header>
  );
};
export default WrapperHeader;
