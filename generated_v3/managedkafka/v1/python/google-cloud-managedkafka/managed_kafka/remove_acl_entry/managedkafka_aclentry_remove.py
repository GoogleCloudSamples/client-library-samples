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

# [START managedkafka_v1_managedkafka_remove_acl_entry]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1

client = managedkafka_v1.ManagedKafkaClient()


def remove_acl_entry(project_id: str, location_id: str, cluster_id: str, acl_id: str) -> None:
    """Removes an ACL entry from an existing Access Control List (ACL).

    Args:
        project_id: The Google Cloud project ID where the Managed Kafka cluster is located.
        location_id: The Google Cloud region where the Kafka cluster is deployed (for example, 'us-central1').
        cluster_id: The ID of the Kafka cluster (for example, 'example-cluster'). Must be 1-63 characters, matching '[a-z]([-a-z0-9]*[a-z0-9])?'.
        acl_id: The Resource Pattern ID of the ACL (for example, 'cluster', 'topic/example-topic', or 'allTopics').
    """
    acl = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/acls/{acl_id}"
    acl_entry = managedkafka_v1.AclEntry(
        principal="User:example-sa@example-project-id.iam.gserviceaccount.com",
        permission_type="ALLOW",
        operation="WRITE",
        host="*",
    )

    request = managedkafka_v1.RemoveAclEntryRequest(
        acl=acl,
        acl_entry=acl_entry,
    )

    try:
        response = client.remove_acl_entry(request=request)
        print(f"ACL deleted: {response.acl_deleted}")
        if response.acl:
            print(f"ACL name: {response.acl.name}")
            print(f"Remaining entries: {len(response.acl.acl_entries)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to remove ACL entry for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, acl_id={acl_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafka_remove_acl_entry]