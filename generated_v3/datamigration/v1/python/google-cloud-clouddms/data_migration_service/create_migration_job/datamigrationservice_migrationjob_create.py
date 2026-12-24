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

# [START datamigration_v1_datamigrationservice_migrationjob_create]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def create_migration_job(
    migration_job_id: str,
    project_id: str,
    location_id: str,
    source_connection_profile_id: str,
    destination_connection_profile_id: str,
) -> None:
    """Use the create_migration_job method

    Args:
        migration_job_id: The caller-specified ID of the migration job to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
        source_connection_profile_id: The ID of the source connection profile.
        destination_connection_profile_id: The ID of the destination connection profile.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    migration_job = clouddms_v1.MigrationJob(
        type_=clouddms_v1.MigrationJob.Type.ONE_TIME,
        source=f"{parent}/connectionProfiles/{source_connection_profile_id}",
        destination=f"{parent}/connectionProfiles/{destination_connection_profile_id}",
        static_ip_connectivity=clouddms_v1.StaticIpConnectivity(),
    )

    try:
        operation = client.create_migration_job(
            parent=parent,
            migration_job_id=migration_job_id,
            migration_job=migration_job,
        )
        response = operation.result()
        print(f"Created migration job: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the migration job ID is unique and does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateMigrationJob request failed for migration job {migration_job_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datamigration_v1_datamigrationservice_migrationjob_create]