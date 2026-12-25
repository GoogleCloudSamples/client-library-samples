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

# [START contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def deploy_issue_model(project_id: str, location_id: str, issue_model_id: str) -> None:
    """Deploys an issue model.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
        issue_model_id: The server-generated ID of the issue model to deploy.
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()
    name = f"projects/{project_id}/locations/{location_id}/issueModels/{issue_model_id}"

    request = contact_center_insights_v1.DeployIssueModelRequest(name=name)

    try:
        operation = client.deploy_issue_model(request=request)
        print("Waiting for issue model deployment to complete...")
        operation.result()
    except google.api_core.exceptions.GoogleAPICallError as e:
        # DeployIssueModelResponse is empty, so completed LROs may omit the response field.
        op = getattr(operation, "operation", None) if "operation" in locals() else None
        if not (op is not None and op.done and not op.HasField("error") and not op.HasField("response")):
            print(
                f"error: failed to deploy issue model {issue_model_id} in "
                f"project {project_id}, location {location_id}: {e}",
                file=sys.stderr,
            )
            raise

    try:
        issue_model = client.get_issue_model(name=name)
        print(f"Issue model deployed successfully: {issue_model.name}")
        print(f"Create Time: {issue_model.create_time}")
        print(f"Display Name: {issue_model.display_name}")
        print(f"State: {issue_model.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve deployed issue model {issue_model_id} in "
            f"project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]