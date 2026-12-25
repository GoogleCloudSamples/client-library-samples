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

# [START discoveryengine_v1alpha_controlservice_control_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.ControlServiceClient()


def create_control(
    location_id: str, data_store_id: str, control_id: str, project_id: str
) -> None:
    """Creates a search control for a data store.

    Args:
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The ID of the DataStore under which the Control is
          created (for example, 'example-data-store-id').
        control_id: The caller-specified ID for the Control (for example,
          'example-control-id').
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )

    control = discoveryengine_v1alpha.Control(
        display_name="Sample Control",
        solution_type=discoveryengine_v1alpha.SolutionType.SOLUTION_TYPE_SEARCH,
        use_cases=[discoveryengine_v1alpha.SearchUseCase.SEARCH_USE_CASE_SEARCH],
        synonyms_action=discoveryengine_v1alpha.Control.SynonymsAction(
            synonyms=["happy", "glad"]
        ),
    )

    try:
        response = client.create_control(
            parent=parent,
            control=control,
            control_id=control_id,
        )
        print(f"Created control: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create control {control_id} in data store {data_store_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_controlservice_control_create]