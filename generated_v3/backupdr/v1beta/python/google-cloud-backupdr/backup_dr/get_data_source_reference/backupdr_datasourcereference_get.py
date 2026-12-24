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

# [START backupdr_v1beta_backupdr_datasourcereference_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta


def get_data_source_reference(
    project_id: str, location_id: str, data_source_reference_id: str
) -> None:
    """Retrieves a DataSourceReference resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        data_source_reference_id: Server-generated ID of the DataSourceReference (for example, 'example-datasourcereference-id').
    """
    client = backupdr_v1beta.BackupDRClient()

    name = f"projects/{project_id}/locations/{location_id}/dataSourceReferences/{data_source_reference_id}"

    request = backupdr_v1beta.GetDataSourceReferenceRequest(name=name)

    try:
        response = client.get_data_source_reference(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Data Source: {response.data_source}")
        print(
            "Data Source Backup Config State:"
            f" {response.data_source_backup_config_state.name}"
        )
        print(f"Data Source Backup Count: {response.data_source_backup_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: DataSourceReference not found for project_id={project_id},"
            f" location={location_id},"
            f" data_source_reference_id={data_source_reference_id}: {e.message}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: GetDataSourceReference failed for project_id={project_id},"
            f" location={location_id},"
            f" data_source_reference_id={data_source_reference_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_datasourcereference_get]