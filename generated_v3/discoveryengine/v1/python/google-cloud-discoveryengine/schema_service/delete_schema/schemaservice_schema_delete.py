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

# [START discoveryengine_v1_schemaservice_schema_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.SchemaServiceClient()


def delete_schema(project_id: str, location_id: str, data_store_id: str, schema_id: str) -> None:
    """Deletes a schema from a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        data_store_id: The caller-chosen ID of the DataStore containing the Schema (for example, 'example-datastore-id').
        schema_id: The caller-chosen ID of the Schema to delete (for example, 'example-schema-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}/schemas/{schema_id}"

    try:
        operation = client.delete_schema(name=name)
        if (
            not operation.operation.done
            or operation.operation.HasField("error")
            or operation.operation.HasField("response")
        ):
            operation.result()
        print(f"Schema deleted: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        if (
            "operation" in locals()
            and operation.operation.done
            and not operation.operation.HasField("error")
            and "neither response nor error set" in str(exc)
        ):
            print(f"Schema deleted: {name}")
        else:
            print(
                f"error: Failed to delete schema {schema_id} in data store {data_store_id} "
                f"(project={project_id}, location={location_id}): {exc}",
                file=sys.stderr,
            )
            raise
# [END discoveryengine_v1_schemaservice_schema_delete]