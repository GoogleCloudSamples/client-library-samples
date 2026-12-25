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

# [START redis_v1_cloudredis_instance_get]
import sys

from google.api_core import exceptions
from google.cloud import redis_v1


def get_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Retrieves details of an existing Redis instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Redis instance is located
            (for example, 'us-central1').
        instance_id: The identifier of the Redis instance (for example,
            'example-instance').
    """
    client = redis_v1.CloudRedisClient()
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        instance = client.get_instance(name=name)
        print(f"Instance Name: {instance.name}")
        print(f"Host: {instance.host}")
        print(f"Port: {instance.port}")
        state_name = getattr(instance.state, "name", instance.state)
        print(f"State: {state_name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get Redis instance {instance_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END redis_v1_cloudredis_instance_get]