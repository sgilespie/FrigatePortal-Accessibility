import { httpClient } from "../utils/httpClient";
import useSWRMutation from "swr/mutation";

export const useUpdateAccessibilitySettings = () => {
  const { trigger, isMutating, error } = useSWRMutation(
    "/settings/accessibility/admin",
    async (url, { arg }) => {
      const { adminId, settings } = arg;

      const response = await httpClient.post(`${url}/${adminId}`, settings);

      return response.data;
    }
  );

  return { trigger, isUpdating: isMutating, error };
};
