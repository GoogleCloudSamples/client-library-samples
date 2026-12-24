// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START redis_v1_cloudrediscluster_export_backup]

import (
	"context"
	"fmt"
	"io"

	redis "cloud.google.com/go/redis/cluster/apiv1"
	"cloud.google.com/go/redis/cluster/apiv1/clusterpb"
)

// exportBackup exports an existing Redis cluster backup to a Google Cloud Storage bucket.
func exportBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupCollectionID string, backupID string, gcsBucket string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupCollections/%s/backups/%s", projectID, locationID, backupCollectionID, backupID)

	client, err := redis.NewCloudRedisClusterClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudRedisClusterClient failed: %w", err)
	}
	defer client.Close()

	req := &clusterpb.ExportBackupRequest{
		Name: name,
		Destination: &clusterpb.ExportBackupRequest_GcsBucket{
			GcsBucket: gcsBucket,
		},
	}

	op, err := client.ExportBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportBackup failed: %w", err)
	}

	backup, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("ExportBackup wait failed: %w", err)
	}

	fmt.Fprintf(w, "Exported backup: %s\n", backup.GetName())
	return nil
}

// [END redis_v1_cloudrediscluster_export_backup]