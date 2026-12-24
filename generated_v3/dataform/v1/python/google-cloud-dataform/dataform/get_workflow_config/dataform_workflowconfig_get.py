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

# [START dataform_v1_dataform_workflowconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def get_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Use the get_workflow_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Dataform repository.
        repository_id: The ID of the Dataform repository containing the workflow config.
        workflow_config_id: The ID of the workflow configuration to fetch.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workflowConfigs/{workflow_config_id}"
    )

    try:
        request = dataform_v1.GetWorkflowConfigRequest(name=name)
        response = client.get_workflow_config(request=request)
        print(f"Retrieved workflow configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetWorkflowConfig request failed for workflow config "
            f"{workflow_config_id} in repository {repository_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_workflowconfig_get]