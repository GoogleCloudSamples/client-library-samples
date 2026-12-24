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

# [START dataform_delete_workflow_config]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1


def delete_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Deletes a workflow configuration from a Dataform repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        repository_id: The ID of the Dataform repository.
        workflow_config_id: The ID of the workflow configuration to delete.
    """
    client = dataform_v1.DataformClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workflowConfigs/{workflow_config_id}"
    )

    request = dataform_v1.DeleteWorkflowConfigRequest(name=name)

    try:
        client.delete_workflow_config(request=request)
        print(f"Deleted workflow configuration: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete workflow configuration "
            f"(project_id={project_id}, location_id={location_id}, "
            f"repository_id={repository_id}, workflow_config_id={workflow_config_id}): "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END dataform_delete_workflow_config]