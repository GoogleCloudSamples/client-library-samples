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

# [START dataform_v1_dataform_workflowconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1
from google.protobuf import field_mask_pb2

client = dataform_v1.DataformClient()


def update_workflow_config(
    project_id: str,
    location_id: str,
    repository_id: str,
    workflow_config_id: str,
) -> None:
    """Updates a Dataform workflow configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region of the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workflow_config_id: The ID of the Dataform workflow configuration to update.
    """
    workflow_config_name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/workflowConfigs/{workflow_config_id}"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["disabled"])

    try:
        existing_config = client.get_workflow_config(name=workflow_config_name)
        workflow_config = dataform_v1.WorkflowConfig(
            name=workflow_config_name,
            release_config=existing_config.release_config,
            disabled=True,
        )
        response = client.update_workflow_config(
            workflow_config=workflow_config,
            update_mask=update_mask,
        )
        print(f"Updated workflow configuration: {response.name}")
        print(f"Disabled status: {response.disabled}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update workflow configuration {workflow_config_id} "
            f"in repository {repository_id} ({project_id}/{location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1_dataform_workflowconfig_update]