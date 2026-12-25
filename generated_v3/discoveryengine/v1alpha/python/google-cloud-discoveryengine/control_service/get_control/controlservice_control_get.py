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

# [START discoveryengine_v1alpha_controlservice_control_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.ControlServiceClient()


def get_control(
    location_id: str, data_store_id: str, control_id: str, project_id: str
) -> None:
    """Retrieves an existing Control resource.

    Args:
        location_id: The Google Cloud location where the service and data store reside (for example, 'global').
        data_store_id: The ID of the parent DataStore.
        control_id: The ID of the Control to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/default_collection/dataStores/{data_store_id}/controls/{control_id}"

    request = discoveryengine_v1alpha.GetControlRequest(name=name)

    try:
        response = client.get_control(request=request)
        print(f"Retrieved control: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get control {control_id} in project {project_id}, location {location_id}, data_store {data_store_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_controlservice_control_get]