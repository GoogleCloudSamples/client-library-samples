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

# [START dataform_v1_dataform_workflowconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def delete_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Delete a workflow configuration in a Dataform repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Dataform repository (for example, 'us-central1').
        repository_id: The ID of the Dataform repository containing the workflow config.
        workflow_config_id: The ID of the workflow config to delete.
    """
    name = client.workflow_config_path(
        project_id, location_id, repository_id, workflow_config_id
    )

    try:
        client.delete_workflow_config(name=name)
        print(f"Deleted workflow configuration: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete workflow configuration {workflow_config_id} "
            f"in repository {repository_id} (project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1_dataform_workflowconfig_delete]