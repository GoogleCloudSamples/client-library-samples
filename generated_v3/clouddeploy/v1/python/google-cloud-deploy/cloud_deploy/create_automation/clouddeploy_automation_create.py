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

# [START clouddeploy_v1_clouddeploy_automation_create]
import sys

from google.api_core import exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def create_automation(
    project_id: str,
    automation_id: str,
    service_account: str,
    location_id: str,
    delivery_pipeline_id: str,
) -> None:
    """Creates an Automation in a Cloud Deploy delivery pipeline.

    Args:
        project_id: The Google Cloud project ID.
        automation_id: The ID to assign to the Automation. Must start with a
          lowercase letter, followed by lowercase letters, numbers, or hyphens.
        service_account: Email address of the user-managed IAM service account
          that creates Cloud Deploy release and rollout resources.
        location_id: The Google Cloud region.
        delivery_pipeline_id: The ID of the parent DeliveryPipeline.
    """
    parent = client.delivery_pipeline_path(
        project_id, location_id, delivery_pipeline_id
    )

    automation = deploy_v1.Automation(
        service_account=service_account,
        selector=deploy_v1.AutomationResourceSelector(
            targets=[deploy_v1.TargetAttribute(id="*")]
        ),
        rules=[
            deploy_v1.AutomationRule(
                advance_rollout_rule=deploy_v1.AdvanceRolloutRule(
                    id="advance-rollout"
                )
            )
        ],
    )

    try:
        operation = client.create_automation(
            parent=parent,
            automation_id=automation_id,
            automation=automation,
        )
        response = operation.result()
        print(f"Created automation: {response.name}")
    except exceptions.AlreadyExists as e:
        print(
            "Error: Verify that the automation ID is unique within the delivery"
            f" pipeline: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateAutomation failed for automation {automation_id} in"
            f" pipeline {delivery_pipeline_id} (location {location_id}, project"
            f" {project_id}): {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_automation_create]