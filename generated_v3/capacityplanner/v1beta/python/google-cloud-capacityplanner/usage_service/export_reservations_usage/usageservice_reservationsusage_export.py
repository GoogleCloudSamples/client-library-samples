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

# [START capacityplanner_v1beta_usageservice_export_reservations_usage]
import sys

import google.api_core.exceptions
from google.cloud import capacityplanner_v1beta


def export_reservations_usage(
    project_id: str, location_id: str, bucket_name: str
) -> None:
    """Exports reservations usage data to Cloud Storage.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region where the reservations usage data
            is located (for example, 'us-central1').
        bucket_name: The Cloud Storage bucket name for the exported file (for
            example, 'example-export-bucket').
    """
    client = capacityplanner_v1beta.UsageServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    output_config = capacityplanner_v1beta.OutputConfig(
        gcs_destination=capacityplanner_v1beta.GcsDestination(
            bucket=bucket_name,
            object="exports/reservations_usage.csv",
        )
    )
    usage_aggregation_method = (
        capacityplanner_v1beta.UsageHistory.AggregationMethod.P50
    )
    cloud_resource_type = "gce-vcpus"

    request = capacityplanner_v1beta.ExportReservationsUsageRequest(
        parent=parent,
        output_config=output_config,
        usage_aggregation_method=usage_aggregation_method,
        cloud_resource_type=cloud_resource_type,
    )

    try:
        operation = client.export_reservations_usage(request=request)
        response = operation.result()
        print(f"Export reservations usage completed: {response}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to export reservations usage for "
            f"project_id={project_id}, location_id={location_id}, "
            f"bucket_name={bucket_name}: {err}",
            file=sys.stderr,
        )
        raise


# [END capacityplanner_v1beta_usageservice_export_reservations_usage]