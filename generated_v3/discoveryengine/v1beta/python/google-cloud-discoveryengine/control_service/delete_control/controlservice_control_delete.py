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

# [START discoveryengine_v1beta_controlservice_control_delete]
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ControlServiceClient()


def delete_control(project_id: str, location_id: str, data_store_id: str, control_id: str) -> None:
    """Deletes a control from a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
        control_id: ID of the Control (for example, 'example-control-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/default_collection/dataStores/{data_store_id}/controls/{control_id}"

    request = discoveryengine_v1beta.DeleteControlRequest(name=name)

    try:
        client.delete_control(request=request)
        print(f"Deleted control: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(f"API call failed: {error}")
        raise
# [END discoveryengine_v1beta_controlservice_control_delete]