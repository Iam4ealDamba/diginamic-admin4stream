"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { FaBars, FaUserCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| WrapperHeader Component ||||||||||||||||||||||||||||||||||||

interface IWrapperHeaderProps {}

const WrapperHeader: FC<IWrapperHeaderProps> = ({}) => {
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
          <div
            tabIndex={0}
            role="button"
            className="btn btn-secondary rounded-field"
          >
            <div className="flex items-center gap-x-2">
              <FaUserCircle aria-label="avatar" className="text-2xl" />
              <p>John Doe</p>
            </div>
          </div>
          <ul
            tabIndex={0}
            role="menu"
            className="menu dropdown-content bg-base-200 rounded-box z-1 mt-4 w-52 p-2 shadow-sm"
          >
            <li>
              <a>Mon profil</a>
            </li>
            <li>
              <a>Deconnexion</a>
            </li>
          </ul>
        </div>
      </div>
    </header>
  );
};
export default WrapperHeader;
