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

# [START redis_create_instance]
import sys

from google.api_core import exceptions
from google.cloud import redis_v1


def create_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Creates a Redis instance in the specified location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis instance is provisioned (for example, 'us-central1').
        instance_id: The logical name of the Redis instance to create (for example, 'example-instance-id').
    """
    client = redis_v1.CloudRedisClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    instance = redis_v1.Instance(
        tier=redis_v1.Instance.Tier.BASIC,
        memory_size_gb=1,
    )

    try:
        operation = client.create_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        response = operation.result()
        print(f"Created Redis instance: {response.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create Redis instance {instance_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise
# [END redis_create_instance]