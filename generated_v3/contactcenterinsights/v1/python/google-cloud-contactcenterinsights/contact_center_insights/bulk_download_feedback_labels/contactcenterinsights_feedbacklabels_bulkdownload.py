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

# [START contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]
import sys
import time

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def bulk_download_feedback_labels(project_id: str, location_id: str) -> None:
    """Exports feedback labels in bulk to Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, us-central1).
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    gcs_destination = (
        contact_center_insights_v1.BulkDownloadFeedbackLabelsRequest.GcsDestination(
            format=contact_center_insights_v1.BulkDownloadFeedbackLabelsRequest.GcsDestination.Format.CSV,
            object_uri=f"gs://{project_id}/feedback-labels",
        )
    )

    request = contact_center_insights_v1.BulkDownloadFeedbackLabelsRequest(
        parent=parent,
        gcs_destination=gcs_destination,
    )

    try:
        operation = client.bulk_download_feedback_labels(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        deadline = time.monotonic() + 300
        while not operation.done():
            if time.monotonic() > deadline:
                raise TimeoutError(
                    f"Timed out waiting for operation {operation.operation.name}"
                )
            time.sleep(5)

        if operation.operation.HasField("error"):
            operation.result()

        metadata = operation.metadata
        print("Bulk download completed successfully.")
        if metadata is not None:
            print(f"Create Time: {metadata.create_time}")
            print(f"End Time: {metadata.end_time}")
            if metadata.partial_errors:
                print(f"Partial Errors: {list(metadata.partial_errors)}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to bulk download feedback labels for project={project_id} location={location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]