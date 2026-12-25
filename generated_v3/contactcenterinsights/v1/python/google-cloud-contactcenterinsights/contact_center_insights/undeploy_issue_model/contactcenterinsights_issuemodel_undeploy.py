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

# [START contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]
import sys
import time

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def undeploy_issue_model(
    project_id: str, location_id: str, issue_model_id: str
) -> None:
    """Undeploys an issue model in Contact Center Insights.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, us-central1).
        issue_model_id: The ID of the issue model to undeploy.
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()
    name = f"projects/{project_id}/locations/{location_id}/issueModels/{issue_model_id}"

    request = contact_center_insights_v1.UndeployIssueModelRequest(
        name=name,
    )

    try:
        operation = client.undeploy_issue_model(request=request)
        print("Waiting for operation to complete...")
        lro = operation.operation
        while not lro.done:
            time.sleep(5)
            lro = client.get_operation(request={"name": lro.name})
        if lro.HasField("error") and lro.error.code != 0:
            raise google.api_core.exceptions.from_grpc_status(
                lro.error.code, lro.error.message
            )
        print(f"Undeployed issue model: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to undeploy issue model (project_id={project_id}, "
            f"location_id={location_id}, issue_model_id={issue_model_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]