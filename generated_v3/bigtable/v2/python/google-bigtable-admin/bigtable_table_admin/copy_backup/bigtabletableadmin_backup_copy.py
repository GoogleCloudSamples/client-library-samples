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

# [START bigtable_v2_bigtabletableadmin_copy_backup]
import datetime
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.protobuf import timestamp_pb2


def copy_backup(
    project_id: str,
    instance_id: str,
    cluster_id: str,
    backup_id: str,
    source_backup: str,
) -> None:
    """Copies an existing Cloud Bigtable backup to a destination cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: ID of the Cloud Bigtable instance containing the destination cluster (for example, 'example-instance-id').
        cluster_id: ID of the destination Cluster (for example, 'example-cluster-id').
        backup_id: ID of the new backup copy to create (for example, 'example-backup-copy-id').
        source_backup: The full resource name of the source backup to copy, of the form 'projects/{project}/instances/{instance}/clusters/{cluster}/backups/{backup}'.
    """
    client = bigtable_admin_v2.BigtableTableAdminClient()

    parent = f"projects/{project_id}/instances/{instance_id}/clusters/{cluster_id}"

    # Set expire_time to 7 hours in the future (must be between 6 hours and 30 days).
    expire_time = timestamp_pb2.Timestamp()
    expire_time.FromDatetime(
        datetime.datetime.now(datetime.timezone.utc) + datetime.timedelta(hours=7)
    )

    try:
        operation = client.copy_backup(
            parent=parent,
            backup_id=backup_id,
            source_backup=source_backup,
            expire_time=expire_time,
        )
        # Block until the long-running operation completes.
        backup = operation.result()
        print(f"Copied backup created: {backup.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to copy backup {backup_id} in {parent} from {source_backup}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_copy_backup]