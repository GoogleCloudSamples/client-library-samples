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

# [START capacityplanner_v1beta_usageservice_export_forecasts]
import sys

import google.api_core.exceptions
from google.cloud import capacityplanner_v1beta

client = capacityplanner_v1beta.UsageServiceClient()


def export_forecasts(project_id: str, location_id: str, bucket_id: str) -> None:
    """Export forecasts using UsageServiceClient.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        bucket_id: The Google Cloud Storage bucket where exported forecasts are stored.
    """
    resource_type = "gce-vcpus"
    parent = f"projects/{project_id}/locations/{location_id}"
    output_config = capacityplanner_v1beta.OutputConfig(
        gcs_destination=capacityplanner_v1beta.GcsDestination(
            bucket=bucket_id,
            object="forecasts_export.csv",
            force=True,
        )
    )

    try:
        request = capacityplanner_v1beta.ExportForecastsRequest(
            parent=parent,
            output_config=output_config,
            resource_type=resource_type,
        )
        operation = client.export_forecasts(request=request)
        operation.result()
        print(f"Exported forecasts to gs://{bucket_id}/forecasts_export.csv")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ExportForecasts request failed for bucket {bucket_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END capacityplanner_v1beta_usageservice_export_forecasts]