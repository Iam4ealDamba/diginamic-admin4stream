"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { motion } from "framer-motion";

// ||||||||||||||||||||||||||||| TransitionComponent Component ||||||||||||||||||||||||||||||||||||

interface ITransitionComponentProps {
  children: React.ReactNode;
}

const TransitionComponent: FC<ITransitionComponentProps> = ({ children }) => {
  // Return
  return (
    <motion.div
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
      transition={{ ease: "easeInOut", duration: 0.75 }}
    >
      {children}
    </motion.div>
  );
};
export default TransitionComponent;
