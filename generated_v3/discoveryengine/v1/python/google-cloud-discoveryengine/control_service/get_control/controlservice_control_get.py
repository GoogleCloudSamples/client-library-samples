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

# [START discoveryengine_v1_controlservice_control_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.ControlServiceClient()


def get_control(project_id: str, location_id: str, data_store_id: str, control_id: str) -> None:
    """Retrieves an existing Control resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        data_store_id: The ID of the DataStore containing the Control.
        control_id: The ID of the Control to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/default_collection/dataStores/{data_store_id}/controls/{control_id}"

    request = discoveryengine_v1.GetControlRequest(name=name)

    try:
        response = client.get_control(request=request)
        print(f"Control Name: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Solution Type: {response.solution_type}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve control project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id} "
            f"control_id={control_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_controlservice_control_get]