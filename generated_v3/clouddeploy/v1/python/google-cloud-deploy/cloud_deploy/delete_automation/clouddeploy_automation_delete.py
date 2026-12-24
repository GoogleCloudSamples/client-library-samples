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

# [START clouddeploy_v1_clouddeploy_automation_delete]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def delete_automation(
    project_id: str,
    location_id: str,
    automation_id: str,
    delivery_pipeline_id: str,
) -> None:
    """Use the delete_automation method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID.
        automation_id: The ID of the Cloud Deploy automation to delete.
        delivery_pipeline_id: The ID of the parent Cloud Deploy delivery pipeline.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}/automations/{automation_id}"
    )

    try:
        operation = client.delete_automation(name=name)
        operation.result()
        print(f"Deleted automation: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteAutomation request failed for automation {automation_id} "
            f"on delivery pipeline {delivery_pipeline_id} in project {project_id} "
            f"and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_automation_delete]