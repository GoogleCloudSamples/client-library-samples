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

# [START biglake_v1_hivemetastoreservice_hivecatalog_delete]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1

client = biglake_hive_v1.HiveMetastoreServiceClient()


def delete_hive_catalog(catalog_id: str, project_id: str) -> None:
    """Deletes an existing Hive catalog.

    Args:
        catalog_id: The ID of the Hive catalog to delete (for example, 'example-catalog-id').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}"

    request = biglake_hive_v1.DeleteHiveCatalogRequest(
        name=name,
    )

    try:
        client.delete_hive_catalog(request=request)
        print(f"Deleted Hive catalog: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete Hive catalog {catalog_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_hivemetastoreservice_hivecatalog_delete]