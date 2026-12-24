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

# [START datamigration_v1_datamigrationservice_generate_ssh_script]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def generate_ssh_script(
    project_id: str, location_id: str, migration_job_id: str, vm: str
) -> None:
    """Generates an SSH script for a Cloud Database Migration Service job.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
        migration_job_id: The ID of the migration job to generate the SSH script for.
        vm: The name of the bastion VM instance to create or use.
    """
    migration_job_path = client.migration_job_path(
        project_id, location_id, migration_job_id
    )

    vm_creation_config = clouddms_v1.VmCreationConfig(
        vm_machine_type="e2-medium",
        subnet="default",
    )

    request = clouddms_v1.GenerateSshScriptRequest(
        migration_job=migration_job_path,
        vm=vm,
        vm_creation_config=vm_creation_config,
    )

    try:
        response = client.generate_ssh_script(request=request)
        print(f"Generated SSH script size: {len(response.script)} bytes")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to generate SSH script for project_id={project_id} "
            f"location_id={location_id} migration_job_id={migration_job_id} "
            f"vm={vm}: {error}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_generate_ssh_script]