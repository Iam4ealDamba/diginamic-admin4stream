"use client";

import { useEffect, useState } from "react";
import { getCookie } from "cookies-next";
import { FaUser } from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { customAxiosClient } from "@/services/axios.service";
import { MemberOneModel } from "@/models/entities/member/member.model";
import ResponseModel from "@/models/response/response.model";
import MemberTabsDetailsComponent from "@/components/tabs/details/member/page";
import MemberTabsEditComponent from "@/components/tabs/edit/member/page";
import { useAppSelector } from "@/store/store";

const ProfilePage = () => {
  const [isLoading, setIsLoading] = useState(true);
  const [member, setMember] = useState<MemberOneModel>();
  const [tabsContent, setTabsContent] = useState({
    details: true,
    edit: false,
  });

  // Reducer
  const currentSlice = useAppSelector((state) => state.current);

  const fetchProfile = async () => {
    if (currentSlice.user) {
      setMember(currentSlice.user);
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchProfile();
  }, [currentSlice.user]);

  return (
    <WrapperComponent>
      {isLoading ? (
        <div className="p-6 space-y-4">
          <div className="skeleton h-6 w-32"></div>
          <div className="skeleton h-6 w-48"></div>
          <div className="skeleton h-6 w-40"></div>
        </div>
      ) : (
        <>
          <section className="flex flex-col gap-y-8">
            <div className="flex items-center gap-x-2">
              <div className="flex items-center justify-center h-10 w-10 rounded-full bg-tw-secondary text-tw-text-light">
                <FaUser className="text-2xl" />
              </div>
              <h1 className="text-xl font-bold">Mon Profil</h1>
            </div>

            {/* Onglets */}
            <div className="flex items-center mt-4 gap-x-6 w-full h-12 border-b-2 border-tw-text-dark/30">
              <button
                className={`text-sm font-semibold ${
                  tabsContent.details ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => setTabsContent({ details: true, edit: false })}
              >
                Détails
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.edit ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => setTabsContent({ details: false, edit: true })}
              >
                Modifier
              </button>
            </div>
          </section>

          {/* Contenu */}
          <section className="mt-6">
            {tabsContent.details ? (
              <MemberTabsDetailsComponent data={member as MemberOneModel} />
            ) : (
              <MemberTabsEditComponent member={member as MemberOneModel} />
            )}
          </section>
        </>
      )}
    </WrapperComponent>
  );
};

export default ProfilePage;
