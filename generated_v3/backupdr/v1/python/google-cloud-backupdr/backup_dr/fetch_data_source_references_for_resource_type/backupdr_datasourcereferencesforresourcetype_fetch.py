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

# [START backupdr_v1_backupdr_fetch_data_source_references_for_resource_type]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1


def fetch_data_source_references_for_resource_type(
    project_id: str, location_id: str, resource_type: str
) -> None:
    """Fetches data source references for a specified resource type.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        resource_type: The Google Cloud resource type to fetch data source references for (for example, 'sqladmin.googleapis.com/Instance').
    """
    client = backupdr_v1.BackupDRClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = backupdr_v1.FetchDataSourceReferencesForResourceTypeRequest(
        parent=parent,
        resource_type=resource_type,
    )

    try:
        response = client.fetch_data_source_references_for_resource_type(
            request=request
        )
        print(
            f"Fetched data source references for resource type: {resource_type}"
        )
        for data_source_reference in response.data_source_references:
            print(f"Data source reference: {data_source_reference}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to fetch data source references for project={project_id} location={location_id} resource_type={resource_type}: {e}",
            file=sys.stderr,
        )
        raise


# [END backupdr_v1_backupdr_fetch_data_source_references_for_resource_type]