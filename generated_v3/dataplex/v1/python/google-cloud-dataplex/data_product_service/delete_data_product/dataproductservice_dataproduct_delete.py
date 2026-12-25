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

# [START dataplex_v1_dataproductservice_dataproduct_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient()


def delete_data_product(
    location_id: str, data_product_id: str, project_id: str
) -> None:
    """Delete a data product in Dataplex.

    Args:
        location_id: The Google Cloud region where the data product is located.
        data_product_id: The ID of the data product to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}"

    try:
        operation = client.delete_data_product(name=name)
        operation.result()
        print(f"Deleted data product: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: delete_data_product failed for data product {data_product_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataplex_v1_dataproductservice_dataproduct_delete]