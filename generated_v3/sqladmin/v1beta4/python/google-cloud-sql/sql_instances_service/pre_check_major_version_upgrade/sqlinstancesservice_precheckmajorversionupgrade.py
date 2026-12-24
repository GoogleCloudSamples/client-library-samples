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

# [START sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def pre_check_major_version_upgrade(project_id: str, instance_id: str) -> None:
    """Pre-checks a major version upgrade on a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesPreCheckMajorVersionUpgradeRequest(
        pre_check_major_version_upgrade_context=sqladmin_v1beta4.PreCheckMajorVersionUpgradeContext(
            target_database_version=sqladmin_v1beta4.SqlDatabaseVersion.POSTGRES_15
        )
    )

    request = sqladmin_v1beta4.SqlInstancesPreCheckMajorVersionUpgradeRequest(
        project=str(project_id),
        instance=instance_id,
        body=body,
    )

    try:
        response = client.pre_check_major_version_upgrade(request=request)
        print(f"Pre-check operation started: {response.name}")
        print(f"Operation status: {response.status}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to pre-check major version upgrade for instance {instance_id!r} in project {project_id!r}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]