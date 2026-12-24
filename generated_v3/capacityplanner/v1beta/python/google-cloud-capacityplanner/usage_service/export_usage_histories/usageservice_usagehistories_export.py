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

# [START capacityplanner_v1beta_usageservice_export_usage_histories]
import sys

import google.api_core.exceptions
from google.cloud import capacityplanner_v1beta

client = capacityplanner_v1beta.UsageServiceClient()


def export_usage_histories(project_id: str, location_id: str, bucket_id: str) -> None:
    """Exports usage histories to a Cloud Storage destination.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located, such as 'us-central1'.
        bucket_id: The name of the Cloud Storage bucket where exported usage history data will be stored.
    """
    resource_type = "gce-vcpus"
    parent = f"projects/{project_id}/locations/{location_id}"
    output_config = capacityplanner_v1beta.OutputConfig(
        gcs_destination=capacityplanner_v1beta.GcsDestination(
            bucket=bucket_id,
            object="usage_histories_export.csv",
        )
    )

    request = capacityplanner_v1beta.ExportUsageHistoriesRequest(
        parent=parent,
        resource_type=resource_type,
        output_config=output_config,
    )

    try:
        operation = client.export_usage_histories(request=request)
        response = operation.result()
        print(f"Export completed: {response}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource and storage bucket exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ExportUsageHistories failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )


# [END capacityplanner_v1beta_usageservice_export_usage_histories]