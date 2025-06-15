import { customAxios } from "@/services/axios.service";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const GET = async (req: NextRequest) => {
  try {
    const id = req.nextUrl.searchParams.get("id");
    const route = apiRoutes.genres.base + "/" + id;
    const data = (await customAxios.get(route)).data;
    return NextResponse.json(data);
  } catch (e) {
    console.log("An error occured: ", e);
    return NextResponse.error();
  }
};
