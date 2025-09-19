"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { FC, useEffect, useState } from "react";
import { usePathname } from "next/navigation";
import { FaAddressCard, FaFilm, FaHome, FaTv, FaUsers } from "react-icons/fa";
import { FaTags } from "react-icons/fa6";
import Link from "next/link";
import { useAppSelector } from "@/store/store";
import { MemberOneModel } from "@/models/entities/member/member.model";

// ||||||||||||||||||||||||||||| WrapperSidebar Component ||||||||||||||||||||||||||||||||||||

interface IWrapperSidebarProps {}

const WrapperSidebar: FC<IWrapperSidebarProps> = ({}) => {
  // Hooks
  const pathname = usePathname();
  const memberSlice = useAppSelector((state) => state.current);

  // States
  const [member, setMember] = useState<MemberOneModel>();
  const [loading, setLoading] = useState(true);
  const [navigation, setNavigation] = useState([
    { name: "Home", icon: FaHome, route: "/", isActive: false },
    { name: "Films", icon: FaFilm, route: "/movies", isActive: false },
    { name: "Series TV", icon: FaTv, route: "/shows", isActive: false },
    { name: "Genres", icon: FaTags, route: "/genres", isActive: false },
    { name: "Membres", icon: FaUsers, route: "/members", isActive: false },
  ]);

  // Handle active link
  const handleNavigation = (currentPath: string) => {
    setNavigation((prev) =>
      prev.map((item) => ({
        ...item,
        isActive: item.route === currentPath,
      }))
    );
  };

  // Au mount -> active route
  useEffect(() => {
    handleNavigation(pathname);
  }, [pathname]);

  // Quand le slice change -> récup du membre
  useEffect(() => {
    if (memberSlice.user) {
      setMember(memberSlice.user);
      setLoading(false);
    }
  }, [memberSlice.user]);

  // Return
  return (
    <aside
      id="sidebar"
      className="relative h-full w-[280px] transition-all duration-300 bg-tw-primary"
    >
      <section id="sidebar-content">
        {/* Logo */}
        <div
          aria-label="logo"
          className="flex items-center justify-center h-[72px]"
        >
          <img src="/logo/logo.svg" alt="image" className="w-[150px]" />
        </div>

        {/* Navigation */}
        <div className="px-6 py-4 space-y-3">
          <h3 className="text-sm font-semibold text-tw-text-light">
            Menu Navigation
          </h3>

          <ul>
            {loading ? (
              // Skeleton pendant chargement
              <>
                <li className="py-2">
                  <div className="skeleton h-6 w-40 rounded"></div>
                </li>
                <li className="py-2">
                  <div className="skeleton h-6 w-32 rounded"></div>
                </li>
                <li className="py-2">
                  <div className="skeleton h-6 w-28 rounded"></div>
                </li>
              </>
            ) : (
              // Navigation filtrée
              navigation
                .filter((item) => {
                  if (item.name === "Membres" && member?.role === "MEMBER") {
                    return false; // on masque pour MEMBER
                  }
                  return true;
                })
                .map((item, track) => (
                  <li className="py-2" key={track}>
                    <Link
                      className={`flex items-center gap-x-2 px-6 py-2 transition-all text-tw-text-light hover:bg-tw-secondary hover:text-white ${
                        item.isActive ? "bg-tw-secondary text-white" : ""
                      }`}
                      href={item.route}
                    >
                      <item.icon className="text-xl" />
                      <p className="text-sm font-semibold">{item.name}</p>
                    </Link>
                  </li>
                ))
            )}
          </ul>
        </div>
      </section>
    </aside>
  );
};

export default WrapperSidebar;
