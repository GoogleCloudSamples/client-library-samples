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

# [START redis_v1_cloudredis_failover_instance]
import sys

import google.api_core.exceptions
from google.cloud import redis_v1


def failover_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Initiates a failover on a Cloud Memorystore for Redis instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis instance is located (for example, 'us-central1').
        instance_id: The identifier of the target Redis instance (for example, 'example-redis-instance').
    """
    client = redis_v1.CloudRedisClient()

    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    data_protection_mode = (
        redis_v1.FailoverInstanceRequest.DataProtectionMode.LIMITED_DATA_LOSS
    )

    request = redis_v1.FailoverInstanceRequest(
        name=name,
        data_protection_mode=data_protection_mode,
    )

    try:
        # FailoverInstance initiates a long-running operation.
        operation = client.failover_instance(request=request)
        response = operation.result()
        print(f"Failover completed successfully for instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to fail over Redis instance "
            f"(project_id={project_id}, location_id={location_id}, "
            f"instance_id={instance_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1_cloudredis_failover_instance]