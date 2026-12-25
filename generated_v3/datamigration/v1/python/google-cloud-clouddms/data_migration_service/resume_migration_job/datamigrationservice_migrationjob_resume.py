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

# [START datamigration_v1_datamigrationservice_resume_migration_job]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def resume_migration_job(
    project_id: str, location_id: str, migration_job_id: str
) -> None:
    """Resumes a stopped migration job in Data Migration Service.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the migration job.
        migration_job_id: The ID of the migration job to resume.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/migrationJobs/{migration_job_id}"
    )

    request = clouddms_v1.ResumeMigrationJobRequest(name=name)

    try:
        operation = client.resume_migration_job(request=request)
        print("Waiting for migration job resume operation to complete...")
        response = operation.result()
        print(f"Resumed migration job: {response.name}")
        print(f"Current state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to resume migration job project_id={project_id} "
            f"location_id={location_id} migration_job_id={migration_job_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END datamigration_v1_datamigrationservice_resume_migration_job]