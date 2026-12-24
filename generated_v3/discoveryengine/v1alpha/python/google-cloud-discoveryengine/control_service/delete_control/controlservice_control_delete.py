# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START discoveryengine_v1alpha_controlservice_control_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.ControlServiceClient()


def delete_control(
    location_id: str, data_store_id: str, control_id: str, project_id: str
) -> None:
    """Deletes an existing Control resource.

    Args:
        location_id: The Google Cloud location where the DataStore is located
          (for example, 'global').
        data_store_id: The ID of the DataStore containing the Control.
        control_id: The caller-assigned identifier of the Control to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/default_collection/dataStores/{data_store_id}"
        f"/controls/{control_id}"
    )

    request = discoveryengine_v1alpha.DeleteControlRequest(name=name)

    try:
        client.delete_control(request=request)
        print(f"Deleted control: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: delete_control failed for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}, "
            f"control_id={control_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_controlservice_control_delete]