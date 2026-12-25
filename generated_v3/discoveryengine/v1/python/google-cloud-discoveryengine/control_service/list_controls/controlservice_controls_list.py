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

# [START discoveryengine_v1_controlservice_controls_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.ControlServiceClient()


def list_controls(project_id: str, location_id: str, data_store_id: str) -> None:
    """List controls associated with a DataStore.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
    """
    parent = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"

    request = discoveryengine_v1.ListControlsRequest(
        parent=parent,
    )

    try:
        response = client.list_controls(request=request)
        for control in response:
            print(f"Control name: {control.name}")
            print(f"Display name: {control.display_name}")
            print(f"Solution type: {control.solution_type}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: list_controls failed for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_controlservice_controls_list]