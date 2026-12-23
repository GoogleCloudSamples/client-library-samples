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

# [START redis_v1beta1_cloudredis_import_instance]
import sys

import google.api_core.exceptions
from google.cloud import redis_v1beta1

client = redis_v1beta1.CloudRedisClient()


def import_instance(
    project_id: str,
    location_id: str,
    instance_id: str,
    gcs_uri: str,
) -> None:
    """Import a Redis RDB snapshot from Cloud Storage into a Redis instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis instance is located (for example, 'us-central1').
        instance_id: The logical name of the Redis instance (for example, 'example-instance').
        gcs_uri: The Cloud Storage URI of the Redis RDB snapshot (for example, 'gs://example-bucket/dump.rdb').
    """
    input_config = redis_v1beta1.InputConfig(
        gcs_source=redis_v1beta1.GcsSource(uri=gcs_uri)
    )
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        operation = client.import_instance(
            name=name,
            input_config=input_config,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Host: {response.host}")
        print(f"Port: {response.port}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: import_instance failed for project_id={project_id} "
            f"location_id={location_id} instance_id={instance_id} gcs_uri={gcs_uri}: {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudredis_import_instance]