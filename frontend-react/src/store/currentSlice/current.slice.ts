import { MemberOneModel } from "@/models/entities/member/member.model";
import { createSlice, PayloadAction } from "@reduxjs/toolkit";

type MemberOneType = {
  user: MemberOneModel;
};

const initialState: MemberOneType = {
  user: {} as MemberOneModel,
};

export const currentSlice = createSlice({
  name: "current",
  initialState,
  reducers: {
    setCurrentUserReducer: (state, action: PayloadAction<MemberOneModel>) => {
      state.user = action.payload;
    },
    setLogoutReducer: (state) => {
      state.user = {} as MemberOneModel;
    },
  },
});

export const { setCurrentUserReducer, setLogoutReducer } = currentSlice.actions;

export default currentSlice.reducer;
