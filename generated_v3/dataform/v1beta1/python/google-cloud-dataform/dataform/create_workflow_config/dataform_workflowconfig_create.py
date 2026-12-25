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

# [START dataform_v1beta1_dataform_workflowconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def create_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
    release_config_id: str,
) -> None:
    """Creates a workflow configuration in a Dataform repository.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        repository_id: ID of the Repository (for example, 'example-repository-id').
        workflow_config_id: The ID to assign to the new WorkflowConfig resource (for example, 'daily-workflow').
        release_config_id: The ID of the Dataform release config to execute.
    """
    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    try:
        # Retrieve the repository's configured service account for strict ActAs validation
        repository = client.get_repository(name=parent)

        workflow_config = dataform_v1beta1.WorkflowConfig(
            release_config=(
                f"projects/{project_id}/locations/{location_id}/"
                f"repositories/{repository_id}/releaseConfigs/{release_config_id}"
            ),
            invocation_config=dataform_v1beta1.InvocationConfig(
                service_account=repository.service_account,
            ),
            cron_schedule="0 6 * * *",
            time_zone="UTC",
        )

        response = client.create_workflow_config(
            parent=parent,
            workflow_config=workflow_config,
            workflow_config_id=workflow_config_id,
        )
        print(f"Created workflow config: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create workflow config {workflow_config_id} in "
            f"project={project_id}, location={location_id}, repository={repository_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END dataform_v1beta1_dataform_workflowconfig_create]