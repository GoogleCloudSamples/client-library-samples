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

# [START managedkafka_v1_managedkafka_acl_update]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1
from google.protobuf import field_mask_pb2

client = managedkafka_v1.ManagedKafkaClient()


def update_acl(
    project_id: str, location_id: str, cluster_id: str, acl_id: str
) -> None:
    """Update an Access Control List (ACL) resource in Managed Service for Apache Kafka.

    Args:
        project_id: The ID of the Google Cloud project hosting the Managed Kafka cluster.
        location_id: The Google Cloud region hosting the Managed Kafka cluster.
        cluster_id: The ID of the Managed Kafka cluster containing the ACL.
        acl_id: The ID of the Kafka ACL to update, which defines the resource pattern
            (for example, 'cluster' or 'allTopics').
    """
    acl_name = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
        f"/acls/{acl_id}"
    )

    try:
        # Retrieve the current ACL to supply its existing etag for concurrency validation
        existing_acl = client.get_acl(name=acl_name)

        acl = managedkafka_v1.Acl(
            name=acl_name,
            etag=existing_acl.etag,
            acl_entries=[
                managedkafka_v1.AclEntry(
                    principal="User:*",
                    permission_type="ALLOW",
                    operation="READ",
                    host="*",
                )
            ],
        )
        update_mask = field_mask_pb2.FieldMask(paths=["acl_entries"])

        response = client.update_acl(acl=acl, update_mask=update_mask)
        print(f"Updated ACL: {response.name}")
        print(f"ACL Entries: {len(response.acl_entries)}")
        print(f"ETag: {response.etag}")
        print(f"Resource Type: {response.resource_type}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_acl failed for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"acl_id={acl_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafka_acl_update]