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

# [START contactcenterinsights_v1_contactcenterinsights_export_insights_data]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def export_insights_data(project_id: str, location_id: str) -> None:
    """Exports Contact Center Insights data to BigQuery.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient(
        client_options={
            "api_endpoint": f"{location_id}-contactcenterinsights.googleapis.com"
        }
    )

    parent = f"projects/{project_id}/locations/{location_id}"
    big_query_destination = (
        contact_center_insights_v1.ExportInsightsDataRequest.BigQueryDestination(
            project_id=project_id,
            dataset="example_insights_dataset",
            table="example_insights_table",
        )
    )

    request = contact_center_insights_v1.ExportInsightsDataRequest(
        parent=parent,
        big_query_destination=big_query_destination,
    )

    try:
        operation = client.export_insights_data(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Export completed successfully: {operation.operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export insights data for project_id={project_id} "
            f"location_id={location_id} dataset=example_insights_dataset: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_export_insights_data]