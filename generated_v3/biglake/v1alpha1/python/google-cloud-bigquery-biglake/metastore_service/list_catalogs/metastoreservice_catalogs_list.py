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

# [START biglake_v1alpha1_metastoreservice_catalogs_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def list_catalogs(location_id: str, project_id: str) -> None:
    """Lists BigLake catalogs in a specified project and location.

    Args:
        location_id: The Google Cloud region where the BigLake metastore is located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = bigquery_biglake_v1alpha1.ListCatalogsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_catalogs(request=request)
        for catalog in page_result:
            print(f"Catalog name: {catalog.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_catalogs failed for project_id={project_id} location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_catalogs_list]