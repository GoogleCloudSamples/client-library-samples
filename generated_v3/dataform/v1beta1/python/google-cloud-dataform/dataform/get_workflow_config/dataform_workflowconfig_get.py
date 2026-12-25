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

# [START dataform_v1beta1_dataform_workflowconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def get_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Retrieves a Dataform workflow configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
        repository_id: The Dataform repository ID.
        workflow_config_id: The Dataform workflow configuration ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/workflowConfigs/{workflow_config_id}"
    )

    request = dataform_v1beta1.GetWorkflowConfigRequest(name=name)

    try:
        response = client.get_workflow_config(request=request)
        print(f"Retrieved workflow config: {response.name}")
        print(f"Release config: {response.release_config}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetWorkflowConfig request failed for workflow config {workflow_config_id} "
            f"in repository {repository_id}, project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_workflowconfig_get]