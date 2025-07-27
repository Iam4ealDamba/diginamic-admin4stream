import { UserOneModel } from "@/models/entities/user/user.model";
import { createSlice, PayloadAction } from "@reduxjs/toolkit";

type UserOneType = {
  user: UserOneModel;
};

const initialState: UserOneType = {
  user: {} as UserOneModel,
};

export const currentSlice = createSlice({
  name: "current",
  initialState,
  reducers: {
    setCurrentUserReducer: (state, action: PayloadAction<UserOneModel>) => {
      state.user = action.payload;
    },
    setLogoutReducer: (state) => {
      state.user = {} as UserOneModel;
    },
  },
});

export const { setCurrentUserReducer, setLogoutReducer } = currentSlice.actions;

export default currentSlice.reducer;
