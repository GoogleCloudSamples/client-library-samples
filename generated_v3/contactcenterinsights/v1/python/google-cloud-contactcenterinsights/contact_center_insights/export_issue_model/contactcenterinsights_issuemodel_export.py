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

# [START contactcenterinsights_v1_contactcenterinsights_export_issue_model]
import sys
import time

from google.api_core import exceptions
from google.cloud import contact_center_insights_v1


def export_issue_model(
    project_id: str,
    location_id: str,
    issue_model_id: str,
    bucket_name: str,
) -> None:
    """Exports an issue model to a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region ID.
        issue_model_id: The server-generated ID of the issue model to export.
        bucket_name: The Cloud Storage bucket name for the exported model.
    """
    # Contact Center Insights requires regional endpoints for regional resources.
    client = contact_center_insights_v1.ContactCenterInsightsClient(
        client_options={
            "api_endpoint": f"{location_id}-contactcenterinsights.googleapis.com"
        }
    )

    name = client.issue_model_path(project_id, location_id, issue_model_id)
    object_uri = f"gs://{bucket_name}/issue-model.json"
    gcs_destination = (
        contact_center_insights_v1.ExportIssueModelRequest.GcsDestination(
            object_uri=object_uri
        )
    )

    request = contact_center_insights_v1.ExportIssueModelRequest(
        name=name,
        gcs_destination=gcs_destination,
    )

    try:
        operation = client.export_issue_model(request=request)
        op = operation.operation
        print(f"Waiting for operation {op.name} to complete...")
        operations_client = client.transport.operations_client
        while not op.done:
            time.sleep(5)
            op = operations_client.get_operation(op.name)
        if op.error.code != 0 or op.error.message:
            raise exceptions.GoogleAPICallError(
                f"Operation {op.name} failed (code={op.error.code}): {op.error.message}"
            )
        print(f"Exported issue model: {name}")
        print(f"Destination URI: {gcs_destination.object_uri}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export issue model {issue_model_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END contactcenterinsights_v1_contactcenterinsights_export_issue_model]