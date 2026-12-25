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

# [START discoveryengine_v1beta_controlservice_control_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ControlServiceClient()


def create_control(project_id: str, location_id: str, data_store_id: str, control_id: str) -> None:
    """Create a control for a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or 'global' where the service is located (for example, 'global').
        data_store_id: The ID of the parent DataStore (for example, 'example-data-store-id').
        control_id: The caller-chosen ID to use for the Control (for example, 'example-control').
    """
    parent = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"

    control = discoveryengine_v1beta.Control(
        display_name="Sample Control",
        solution_type=discoveryengine_v1beta.SolutionType.SOLUTION_TYPE_SEARCH,
        use_cases=[discoveryengine_v1beta.SearchUseCase.SEARCH_USE_CASE_SEARCH],
        synonyms_action=discoveryengine_v1beta.Control.SynonymsAction(
            synonyms=["television", "tv"],
        ),
    )

    try:
        response = client.create_control(
            parent=parent,
            control=control,
            control_id=control_id,
        )
        print(f"Created control: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Solution type: {response.solution_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create control {control_id} in project={project_id}, "
            f"location={location_id}, data_store={data_store_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_controlservice_control_create]