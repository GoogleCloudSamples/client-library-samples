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

# [START datamigration_v1_datamigrationservice_generate_tcp_proxy_script]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def generate_tcp_proxy_script(
    project_id: str,
    location_id: str,
    subnetwork_id: str,
    migration_job_id: str,
) -> None:
    """Generates a TCP proxy script for a Database Migration Service job.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region) of the migration job (for example, 'us-central1').
        subnetwork_id: The ID of the Compute Engine subnetwork (for example, 'default').
        migration_job_id: The ID of the migration job.
    """
    vm_subnet = f"projects/{project_id}/regions/{location_id}/subnetworks/{subnetwork_id}"
    vm_machine_type = "e2-medium"
    vm_name = "tcp-proxy-vm"
    migration_job = client.migration_job_path(
        project_id, location_id, migration_job_id
    )

    request = clouddms_v1.GenerateTcpProxyScriptRequest(
        migration_job=migration_job,
        vm_name=vm_name,
        vm_machine_type=vm_machine_type,
        vm_subnet=vm_subnet,
    )

    try:
        response = client.generate_tcp_proxy_script(request=request)
        print("Generated TCP proxy script successfully.")
        print(f"Script content length: {len(response.script)} characters")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to generate TCP proxy script for project={project_id}, "
            f"location={location_id}, migration_job={migration_job_id}, "
            f"subnetwork={subnetwork_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_generate_tcp_proxy_script]