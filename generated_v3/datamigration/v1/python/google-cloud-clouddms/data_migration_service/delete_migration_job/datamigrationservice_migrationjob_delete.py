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

# [START datamigration_v1_datamigrationservice_migrationjob_delete]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def delete_migration_job(
    project_id: str, location_id: str, migration_job_id: str
) -> None:
    """Use the delete_migration_job method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the migration job is located.
        migration_job_id: The identifier of the migration job to delete. Read this from an existing migration job in the specified project and region.
    """
    name = f"projects/{project_id}/locations/{location_id}/migrationJobs/{migration_job_id}"

    try:
        operation = client.delete_migration_job(name=name)
        operation.result()
        print(f"Deleted migration job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteMigrationJob request failed for migration job {migration_job_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datamigration_v1_datamigrationservice_migrationjob_delete]