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

# [START sqladmin_v1_sqlinstancesservice_import]
import sys

import googleapiclient.discovery
import googleapiclient.errors


def import_(project: str, instance_id: str) -> None:
    """Imports data into a Cloud SQL instance.

    Args:
        project: The Google Cloud project ID of the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID to import data into.
    """
    service = googleapiclient.discovery.build("sqladmin", "v1")

    bucket_name = f"example-sql-{project}"
    dump_file = "example-dump.sql"
    database_name = "example-database"

    # The Cloud SQL service account requires read access to the Cloud Storage object.
    body = {
        "importContext": {
            "uri": f"gs://{bucket_name}/{dump_file}",
            "database": database_name,
            "fileType": "SQL",
        }
    }

    try:
        response = (
            service.instances()
            .import_(project=project, instance=instance_id, body=body)
            .execute()
        )
        print(f"Operation name: {response.get('name')}")
        print(f"Operation status: {response.get('status')}")
    except googleapiclient.errors.HttpError as error:
        print(
            f"error: failed to import into Cloud SQL instance {instance_id} in project {project}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1_sqlinstancesservice_import]