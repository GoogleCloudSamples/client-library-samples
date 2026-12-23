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

# [START redis_v1beta1_cloudredis_export_instance]
import sys

import google.api_core.exceptions
from google.cloud import redis_v1beta1

client = redis_v1beta1.CloudRedisClient()


def export_instance(
    project_id: str,
    location_id: str,
    instance_id: str,
    gcs_destination_uri: str,
) -> None:
    """Exports the contents of a Redis instance to a Google Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the instance is hosted (for example, 'us-central1').
        instance_id: Identifier of the target Redis instance (for example, 'example-instance-id').
        gcs_destination_uri: The Cloud Storage URI for the exported snapshot (for example, 'gs://example-bucket/redis_dump.rdb').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    output_config = redis_v1beta1.OutputConfig(
        gcs_destination=redis_v1beta1.GcsDestination(uri=gcs_destination_uri)
    )

    request = redis_v1beta1.ExportInstanceRequest(
        name=name,
        output_config=output_config,
    )

    try:
        operation = client.export_instance(request=request)
        print(f"Waiting for export operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Export completed for instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export Redis instance {instance_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudredis_export_instance]