"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";

// ||||||||||||||||||||||||||||| RegularModalComponent Component ||||||||||||||||||||||||||||||||||||

interface IRegularModalComponentProps {
  children: React.ReactNode;
  showModal: boolean;
}

const RegularModalComponent: FC<IRegularModalComponentProps> = ({
  children,
  showModal = false,
}) => {
  // Return
  return (
    <div
      aria-label="modal"
      className="fixed top-0 left-0 z-50 flex h-full w-full items-center justify-center bg-black/50"
      hidden={!showModal}
    >
      <div
        aria-label="modal-content"
        className="w-full h-full max-w-[700px] max-h-[360px] flex flex-col gap-y-4 rounded-lg bg-tw-text-light p-8"
      >
        {children}
      </div>
    </div>
  );
};
export default RegularModalComponent;
