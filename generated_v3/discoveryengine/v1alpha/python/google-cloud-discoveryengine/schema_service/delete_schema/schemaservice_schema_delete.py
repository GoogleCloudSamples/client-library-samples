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

# [START discoveryengine_v1alpha_schemaservice_schema_delete]
import sys
import time

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SchemaServiceClient()


def delete_schema(
    project_id: str, location_id: str, data_store_id: str, schema_id: str
) -> None:
    """Delete a schema from a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The ID of the DataStore containing the schema. Read this
          from an existing DataStore or provide the caller-chosen ID.
        schema_id: The ID of the Schema to delete. Read this from an existing
          Schema or provide the caller-chosen ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}/schemas/{schema_id}"

    request = discoveryengine_v1alpha.DeleteSchemaRequest(name=name)

    try:
        operation = client.delete_schema(request=request)
        while not operation.operation.done:
            time.sleep(1)
            operation.done()
        if operation.operation.HasField("error") or operation.operation.HasField(
            "response"
        ):
            operation.result()
        print(f"Deleted schema: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete schema {schema_id} in data_store {data_store_id} (project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_schemaservice_schema_delete]