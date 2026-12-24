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

// [START redis_v1_cloudredis_export_instance]

import (
	"context"
	"fmt"
	"io"

	redis "cloud.google.com/go/redis/apiv1"
	redispb "cloud.google.com/go/redis/apiv1/redispb"
)

// exportInstance exports the contents of a Redis instance to a Google Cloud Storage bucket.
func exportInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, bucketName string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)
	outputConfig := &redispb.OutputConfig{
		Destination: &redispb.OutputConfig_GcsDestination{
			GcsDestination: &redispb.GcsDestination{
				Uri: fmt.Sprintf("gs://%s/redis-backup.rdb", bucketName),
			},
		},
	}

	client, err := redis.NewCloudRedisClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudRedisClient failed: %w", err)
	}
	defer client.Close()

	req := &redispb.ExportInstanceRequest{
		Name:         name,
		OutputConfig: outputConfig,
	}

	op, err := client.ExportInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportInstance failed: %w", err)
	}

	// ExportInstance is a long-running operation; wait for it to complete.
	instance, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for ExportInstance operation failed: %w", err)
	}

	fmt.Fprintf(w, "Exported instance: %s\n", instance.GetName())

	return nil
}

// [END redis_v1_cloudredis_export_instance]
