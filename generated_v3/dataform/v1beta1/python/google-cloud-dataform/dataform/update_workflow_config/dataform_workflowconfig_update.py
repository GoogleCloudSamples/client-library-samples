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

# [START dataform_v1beta1_dataform_workflowconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1
from google.protobuf import field_mask_pb2


def update_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Updates a Dataform workflow configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform location (for example, us-central1).
        repository_id: The ID of the Dataform repository.
        workflow_config_id: The ID of the Dataform workflow configuration to update.
    """
    client = dataform_v1beta1.DataformClient()

    resource_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workflowConfigs/{workflow_config_id}"
    )

    try:
        # Retrieve the existing configuration to populate required fields.
        existing_workflow_config = client.get_workflow_config(name=resource_name)

        workflow_config = dataform_v1beta1.WorkflowConfig(
            name=resource_name,
            release_config=existing_workflow_config.release_config,
            disabled=True,
        )
        update_mask = field_mask_pb2.FieldMask(paths=["disabled"])

        response = client.update_workflow_config(
            workflow_config=workflow_config,
            update_mask=update_mask,
        )
        print(f"Updated workflow configuration: {response.name}")
        print(f"Disabled status: {response.disabled}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateWorkflowConfig request failed for workflow config "
            f"{workflow_config_id} in repository {repository_id}, location "
            f"{location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_workflowconfig_update]