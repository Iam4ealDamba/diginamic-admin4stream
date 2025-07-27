"use client";

import WrapperComponent from "@/wrapper/wrapper";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { motion } from "framer-motion";

// ||||||||||||||||||||||||||||| GlobalLoadingPage Component ||||||||||||||||||||||||||||||||||||

interface GlobalLoadingPageProps {}

const GlobalLoadingPage: FC<GlobalLoadingPageProps> = ({}) => {
  // Return
  return (
    <motion.section
      className="h-full"
      initial={{ opacity: 1 }}
      animate={{ opacity: 0 }}
      transition={{ ease: "easeInOut", duration: 1 }}
    >
      <div className="flex justify-center items-center h-full gap-x-6">
        <h1 className="text-3xl font-bold text-gray-900">Chargement</h1>
        <div className="animate-spin rounded-full h-10 w-10 border-t-2 border-b-2 border-gray-900"></div>
      </div>
    </motion.section>
  );
};
export default GlobalLoadingPage;
