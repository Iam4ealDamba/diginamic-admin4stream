"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { usePathname } from "next/navigation";

import { FaAddressCard, FaFilm, FaHome, FaTv, FaUsers } from "react-icons/fa";
import Link from "next/link";
import { FaTags } from "react-icons/fa6";

// ||||||||||||||||||||||||||||| WrapperSidebar Component ||||||||||||||||||||||||||||||||||||

interface IWrapperSidebarProps {}

const WrapperSidebar: FC<IWrapperSidebarProps> = ({}) => {
  // Hooks
  const pathname = usePathname();

  // Variables
  const [navigation, setNavigation] = useState([
    {
      name: "Home",
      icon: FaHome,
      route: "/",
      isActive: false,
    },
    {
      name: "Films",
      icon: FaFilm,
      route: "/movies",
      isActive: false,
    },
    {
      name: "Series TV",
      icon: FaTv,
      route: "/shows",
      isActive: false,
    },
    {
      name: "Genres",
      icon: FaTags,
      route: "/genres",
      isActive: false,
    },
    {
      name: "Membres",
      icon: FaUsers,
      route: "/members",
      isActive: false,
    },
    {
      name: "Abonnés",
      icon: FaAddressCard,
      route: "/subscribers",
      isActive: false,
    },
  ]);

  // Functions
  const handleNavigation = () => {
    let navOcc = navigation.map((item) => {
      if (item.route === pathname) {
        item.isActive = true;
      }
      return item;
    });
    setNavigation(navOcc);
  };

  useEffect(() => {
    handleNavigation();
  }, []);

  // Return
  return (
    <aside
      id="sidebar"
      className="relative h-full w-[280px] transition-all duration-300 bg-tw-primary"
    >
      <section id="sidebar-content">
        <div
          aria-label="logo"
          className="flex items-center justify-center h-[72px]"
        >
          <img src="/logo/logo.svg" alt="image" className="w-[150px]" />
        </div>
        <div className="px-6 py-4 space-y-3">
          <h3 className="text-sm font-semibold text-tw-text-light">
            Menu Navigation
          </h3>
          <ul>
            {navigation.map((item, track) => (
              <li className="py-2" key={track}>
                <Link
                  className={`flex items-center gap-x-2 px-6 py-2 transition-all text-tw-text-light hover:bg-tw-secondary hover:text-white ${
                    item.isActive ? "bg-tw-secondary text-white" : ""
                  }}`}
                  href={item.route}
                >
                  {/* <ng-icon [name]="item.icon" className="text-xl"></ng-icon> */}
                  <item.icon className="text-xl" />
                  <p className="text-sm font-semibold">{item.name}</p>
                </Link>
              </li>
            ))}
          </ul>
        </div>
      </section>
    </aside>
  );
};
export default WrapperSidebar;
